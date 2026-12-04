package irvine.oeis.a400;

import irvine.oeis.a003.A003415;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A400153 a(0)=a(1)=1, after which a(n) = p^{the most significant digit of n' in primorial base, A049345}, where p is the corresponding radix prime of the most significant digit, and n' stands for the arithmetic derivative of n, A003415(n).
 * is the corresponding radix prime of the most significant digit, and n' stands for the arithmetic derivative of n,
 * A003415(n).
 * @author Gregory Morse
 */
public class A400153 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A400153() {
    super(0, new A003415(), new A400152()::a);
  }
}
