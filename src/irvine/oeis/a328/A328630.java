package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328630 a(n) is the number of prime factors in A328624(n), counted with multiplicity.
 * @author Gregory Morse
 */
public class A328630 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A328630() {
    super(0, new A328624(), x -> Functions.BIG_OMEGA.z(x));
  }
}
