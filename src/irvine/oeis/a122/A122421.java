package irvine.oeis.a122;

import irvine.oeis.a070.A070769;
import irvine.oeis.prime.PrimePrefixSequence;

/**
 * A122421 Soldner primes: primes formed from concatenation of decimal digits of Soldner's constant.
 * @author Georg Fischer
 */
public class A122421 extends PrimePrefixSequence {

  /** Construct the sequence. */
  public A122421() {
    super(new A070769(), 4);
  }
}
