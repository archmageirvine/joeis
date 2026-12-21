package irvine.oeis.a129;

import irvine.oeis.triangle.SkewDyckFactorTriangle;

/**
 * A129157 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having k primitive non-Dyck factors (n&gt;=0; 0&lt;=k&lt;=floor((n+1)/3)).
 * @author Gregory Morse
 */
public class A129157 extends SkewDyckFactorTriangle {

  /** Construct the sequence. */
  public A129157() {
    super(0, n -> (n + 1) / 3, Factor.NON_DYCK);
  }
}
