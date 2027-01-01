package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.oeis.MultiplicativeSequence;

/**
 * A321167 The e-unitary Euler function: a(1) = 1, a(n) = Product uphi(e(i)) for n = Product p(i)^e(i), where uphi is the unitary totient function (A047994).
 * @author Gregory Morse
 */
public class A321167 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A321167() {
    super(1, (p, e) -> Functions.UPHI.z(e));
  }
}
