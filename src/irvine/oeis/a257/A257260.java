package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A257260 One-based position of the rightmost zero in the factorial base representation of n (A007623), 0 if no nonleading zeros present.
 * nonleading zeros present.
 * @author Gregory Morse
 */
public class A257260 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A257260() {
    super(1, new A001477().skip(1), n -> FactorialBaseDigits.rightmost(n, Z.ZERO));
  }
}
