package irvine.oeis.a264;

import irvine.oeis.gf.RogersRamanujanSeries;

/**
 * A264594 Let G[1](q) denote the g.f. for A003114 and G[2](q) the g.f. for A003106 (the two Rogers-Ramanujan identities). For i&gt;=3, let G[i](q) = (G[i-1](q)-G[i-2](q))/q^(i-2). Sequence gives coefficients of G[7](q).
 * @author Gregory Morse
 */
public class A264594 extends RogersRamanujanSeries {

  /** Construct the sequence. */
  public A264594() {
    super(6);
  }
}
