package irvine.oeis.a251;

import irvine.math.function.Functions;
import irvine.oeis.a098.A098548;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A251141 Total number of prime factors of A098548(n).
 * @author Gregory Morse
 */
public class A251141 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A251141() {
    super(1, new A098548(), Functions.BIG_OMEGA::z);
  }
}
