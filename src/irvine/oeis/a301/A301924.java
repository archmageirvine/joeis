package irvine.oeis.a301;

import irvine.math.MemoryFunction1;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InverseEulerTransform;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A301924 Regular triangle where T(n,k) is the number of unlabeled k-uniform connected hypergraphs spanning n vertices.
 * @author Gregory Morse
 */
public class A301924 extends BaseTriangle {

  private final A301922 mAll = new A301922();
  private final MemoryFunction1<DirectSequence> mColumns = new MemoryFunction1<>() {
    @Override
    protected DirectSequence compute(final int k) {
      return DirectSequence.create(new InverseEulerTransform(1, new LambdaSequence(1, n -> n < k ? Z.ZERO : mAll.a(n, k))));
    }
  };

  /** Construct the sequence. */
  public A301924() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mColumns.get(k).a(n);
  }
}
