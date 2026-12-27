package irvine.oeis.a077;

import irvine.oeis.a078.A078361;

/**
 * A077428 Minimal (positive) solution a(n) of Pell equation a(n)^2 - D(n)*b(n)^2 = +4 with D(n)= A077425(n). The companion sequence is b(n)=A078355(n).
 * @author Gregory Morse
 */
public class A077428 extends A078361 {

  /** Construct the sequence. */
  public A077428() {
    super(new A077425(), true, t -> t[0]);
  }
}
