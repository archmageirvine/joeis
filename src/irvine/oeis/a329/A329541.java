package irvine.oeis.a329;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.a328.A328773;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A329541 Triangle read by rows: T(n,k) is the number of colored digraphs on n nodes with exactly k colors assigned in a fix order according the node count (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A329541 extends BaseTriangle {

  /** Construct the sequence. */
  public A329541() {
    super(1, 1, 1);
  }

  protected Z weight(final int[] sizes) {
    return Z.ONE;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return IntegerPartition.iterate(n, Z.ZERO, (s, p) -> p.length == k ? s.add(weight(p).multiply(A328773.count(p))) : s);
  }
}
