package irvine.oeis.a008;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A008777 Number of dots and dashes used when representing n-th letter in Morse code.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A008777 extends FiniteSequence {

  // Binary tree with root at 1, dot to the left, dash to the right.
  private static final String TREE = "  ETIANMSURWDKGOHVF L PJBXCYZQ";

  private static int encode(final int node, final int base, final int dot, final int dash) {
    return node == 1 ? 0 : base * encode(node / 2, base, dot, dash) + ((node & 1) == 0 ? dot : dash);
  }

  protected A008777(final int base, final int dot, final int dash) {
    super(1, FINITE, IntStream.rangeClosed('A', 'Z').map(c -> encode(TREE.indexOf(c), base, dot, dash)).toArray());
  }

  /** Construct the sequence. */
  public A008777() {
    this(1, 1, 1);
  }
}
