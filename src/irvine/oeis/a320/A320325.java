package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A320325 Numbers whose product of prime indices is a perfect power.
 * @author Gregory Morse
 */
public class A320325 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A320325() {
    super(false, p -> Z.valueOf(product(p)).isPower() != null);
  }
}
