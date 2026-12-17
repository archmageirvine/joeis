package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.a291.A291698;

/**
 * A292306 a(n) = [x^n] Product_{k&gt;=1} (1 + n^n*x^k).
 * @author Gregory Morse
 */
public class A292306 extends A291698 {

  /** Construct the sequence. */
  public A292306() {
    super(n -> Z.valueOf(n).pow(n));
  }
}
