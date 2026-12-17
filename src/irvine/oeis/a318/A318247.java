package irvine.oeis.a318;

import irvine.math.function.Functions;
import irvine.oeis.a291.A291698;

/**
 * A318247 a(n) = [x^n] Product_{k&gt;=1} (1 + n!*x^k).
 * @author Gregory Morse
 */
public class A318247 extends A291698 {

  /** Construct the sequence. */
  public A318247() {
    super(Functions.FACTORIAL::z);
  }
}
