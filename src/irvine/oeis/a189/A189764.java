package irvine.oeis.a189;

import irvine.math.z.Z;
import irvine.oeis.a099.A099303;

/**
 * A189764 Greatest integer x such that x' = 2n and x is not a semiprime, or 0 if there is no such x, where x' is the arithmetic derivative (A003415).
 * @author Gregory Morse
 */
public class A189764 extends A099303 {

  /** Construct the sequence. */
  public A189764() {
    super(false, false);
    setOffset(1);
  }

  @Override
  public Z next() {
    final Z result = super.next();
    super.next();
    return result;
  }
}
