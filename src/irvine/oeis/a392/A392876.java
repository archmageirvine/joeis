package irvine.oeis.a392;

import irvine.oeis.a276.A276076;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A392876 a(n) = A276076(n) mod A117366(A276076(n)), where A117366 gives the smallest prime greater than the largest prime dividing n, and A276076 is the factorial base exp-function.
 * largest prime dividing n, and A276076 is the factorial base exp-function.
 * @author Gregory Morse
 */
public class A392876 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A392876() {
    super(0, new A276076(), A392865::residue);
  }
}
