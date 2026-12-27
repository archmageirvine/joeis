package irvine.oeis.a077;

import irvine.oeis.a078.A078361;

/**
 * A077057 Minimal positive solution a(n) of Diophantine equation a(n)^2 - a(n)*b(n) - G(n)*b(n)^2 = +1 or -1 with G(n) := A078358(n). The companion sequence is b(n)=A077058(n).
 * @author Gregory Morse
 */
public class A077057 extends A078361 {

  /** Construct the sequence. */
  public A077057() {
    super(new A077425(), false, t -> t[0].add(t[1]).divide2());
  }
}
