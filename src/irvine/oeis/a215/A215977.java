package irvine.oeis.a215;

import irvine.oeis.MultisetComponents;

/**
 * A215977 Number T(n,k) of simple unlabeled graphs on n nodes with exactly k connected components that are trees or cycles; triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A215977 extends MultisetComponents {

  /** Construct the sequence. */
  public A215977() {
    super(0, new A215981());
  }
}
