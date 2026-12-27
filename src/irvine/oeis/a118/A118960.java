package irvine.oeis.a118;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a105.A105272;

/**
 * A118960 Row 3 of array in A105272.
 * @author Gregory Morse
 */
public class A118960 extends LambdaSequence {

  /** Construct the sequence. */
  public A118960() {
    super(3, n -> A105272.order(Math.toIntExact(n), 3));
  }
}
