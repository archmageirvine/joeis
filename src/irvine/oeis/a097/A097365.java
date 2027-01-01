package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.oeis.a096.A096421;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A097365 Largest prime factor of A096421(n).
 * @author Gregory Morse
 */
public class A097365 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A097365() {
    super(3, new A096421().skip(2), Functions.GPF::z);
  }
}
