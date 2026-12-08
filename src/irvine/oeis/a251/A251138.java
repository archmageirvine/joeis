package irvine.oeis.a251;

import irvine.math.function.Functions;
import irvine.oeis.a098.A098550;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A251138 Number of distinct prime factors of A098550(n).
 * @author Gregory Morse
 */
public class A251138 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A251138() {
    super(1, new A098550(), Functions.OMEGA::z);
  }
}
