package irvine.oeis.a189;

import irvine.math.z.Z;
import irvine.oeis.a099.A099303;

/**
 * A189762 Greatest integer x such that x' = 2n+1, or 0 if there is no such x, where x' is the arithmetic derivative (A003415).
 * @author Gregory Morse
 */
public class A189762 extends A099303 {

  /** Construct the sequence. */
  public A189762() {
    super(true, true);
    setOffset(1);
  }

  @Override
  public Z next() {
    super.next();
    return super.next();
  }
}
