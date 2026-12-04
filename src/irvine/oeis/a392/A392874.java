package irvine.oeis.a392;

import irvine.oeis.a005.A005940;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A392874 a(n) = A005940(1+n) mod A117366(A005940(1+n)), where A117366 gives the smallest prime greater than the largest prime dividing n, and A005940 is Doudna-sequence.
 * largest prime dividing n, and A005940 is Doudna-sequence.
 * @author Gregory Morse
 */
public class A392874 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A392874() {
    super(0, new A005940(), A392865::residue);
  }
}
