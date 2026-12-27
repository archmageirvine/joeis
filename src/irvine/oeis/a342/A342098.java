package irvine.oeis.a342;

import irvine.oeis.a179.A179046;

/**
 * A342098 Number of (necessarily strict) integer partitions of n with all adjacent parts having quotients &gt; 2.
 * @author Gregory Morse
 */
public class A342098 extends A179046 {

  // A unit of slack propagates with weights 1, 2, 4, ... .
  private static int weight(final int k) {
    return (1 << k) - 1;
  }

  /** Construct the sequence. */
  public A342098() {
    super(A342098::weight, A342098::weight);
  }
}
