package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.a048.A048673;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A305902 Restricted growth sequence transform of A305900(A048673(n)).
 * @author Gregory Morse
 */
public class A305902 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A305902() {
    // A305900 identifies primes above 3; all other inputs have distinct labels.
    super(1, new SimpleTransformSequence(1, new A048673(), k -> k.compareTo(Z.FIVE) > 0 && k.isProbablePrime() ? Z.FIVE : k));
  }
}
