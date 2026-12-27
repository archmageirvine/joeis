package irvine.oeis.a077;

import irvine.oeis.a078.A078361;

/**
 * A077058 Minimal positive solution a(n) of Diophantine equation b(n)^2 - b(n)*a(n) - G(n)*a(n)^2 = +1 or -1 with G(n) := A078358(n). The companion sequence is b(n)=A077057(n).
 * @author Gregory Morse
 */
public class A077058 extends A078361 {

  /** Construct the sequence. */
  public A077058() {
    super(new A077425(), false, t -> t[1]);
  }
}
