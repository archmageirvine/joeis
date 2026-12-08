package irvine.oeis.a251;

import irvine.math.function.Functions;
import irvine.oeis.a098.A098550;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A251140 Total number of prime factors of A098550(n).
 * @author Gregory Morse
 */
public class A251140 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A251140() {
    super(1, new A098550(), Functions.BIG_OMEGA::z);
  }
}
