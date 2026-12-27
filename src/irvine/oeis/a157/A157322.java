package irvine.oeis.a157;

/**
 * A157322 Symmetrical Hahn weights on q-form factorials:m=3;q=4; q-form:t(n,m)=If[m == 0, n!, Product[Sum[(m + 1)^i, {i, 0, k - 1}], {k, 1, n}]]; Hahn weight:b(n,k,m)=If[n == 0, 1, (n!*t[m + 1, k]*t[m + 1, n - k])/(k!*(n - k)!*t[1, n])].
 * @author Gregory Morse
 */
public class A157322 extends A157320 {

  /** Construct the sequence. */
  public A157322() {
    super(3);
  }
}
