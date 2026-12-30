package irvine.oeis.a377;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a204.A204232;

/**
 * A377421 Numbers whose binary reversal is prime and unequal to the original number.
 * @author Gregory Morse
 */
public class A377421 extends FilterSequence {

  /** Construct the sequence. */
  public A377421() {
    super(1, new A204232(), t -> !Functions.REVERSE.z(2, t).equals(t));
  }
}
