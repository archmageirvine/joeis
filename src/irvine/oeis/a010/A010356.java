package irvine.oeis.a010;

import irvine.math.nauty.GenerateGraphs;
import irvine.math.nauty.GraphProcessor;
import irvine.math.nauty.Multigraph;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A010356 Triangle of single-edge stars with n edges by cyclotomic index.
 * @author Gregory Morse
 */
public class A010356 extends AbstractSequence {

  private final boolean mSimple;
  private int mEdges;
  private int mVertices = 0;

  protected A010356(final int offset, final boolean simple) {
    super(offset);
    mEdges = offset - 1;
    mSimple = simple;
  }

  /** Construct the sequence. */
  public A010356() {
    this(3, true);
  }

  static void generate(final int vertices, final int edges, final boolean simple, final GraphProcessor processor) {
    final GenerateGraphs gg = new GenerateGraphs(1);
    gg.setConnectionLevel(2);
    gg.setVertices(vertices);
    gg.setMinEdges(simple ? edges : vertices);
    gg.setMaxEdges(edges);
    gg.setMaxDeg(Multigraph.NOLIMIT);
    gg.setProcessor(processor);
    gg.sanitizeParams();
    gg.run(0, 0, 0);
  }

  @Override
  public Z next() {
    // At fixed edge count, increasing cycle rank means decreasing vertex count.
    if (--mVertices < 2 || (mSimple && mVertices * (mVertices - 1) < 2 * mEdges)) {
      mVertices = ++mEdges;
    }
    if (mVertices == 2) {
      return Z.ONE;
    }
    final Multigraph multi = new Multigraph(null);
    generate(mVertices, mEdges, mSimple, g -> multi.multi(g, 0, mEdges, mEdges, Multigraph.NOLIMIT, Multigraph.NOLIMIT, false));
    return Z.valueOf(multi.getGraphsOutputCount());
  }
}
