package irvine.oeis.a078;

import irvine.oeis.a077.A077425;

/**
 * A078355 Minimal (positive) solution a(n) of Pell equation b(n)^2 - D(n)*a(n)^2 = +4 with D(n)= A077425(n). The companion sequence is a(n)=A077428(n).
 * @author Gregory Morse
 */
public class A078355 extends A078361 {

  /** Construct the sequence. */
  public A078355() {
    super(new A077425(), true, t -> t[1]);
  }
}
