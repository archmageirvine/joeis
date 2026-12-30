package irvine.oeis.a185;

import irvine.math.function.Functions;
import irvine.oeis.a027.A027623;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A185894 a(n) = A001222(A027623(n)).
 * @author Gregory Morse
 */
public class A185894 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A185894() {
    super(0, new A027623(), n -> Functions.BIG_OMEGA.z(n));
  }
}
