package irvine.oeis.a306;

import irvine.oeis.base.Factorions;

/**
 * A306955 Let f map k to the sum of the factorials of the digits of k (A061602); sequence lists numbers such that f(f(f(k)))=k.
 * @author Georg Fischer
 */
public class A306955 extends Factorions {

  /** Construct the sequence. */
  public A306955() {
    super(n -> sum(sum(sum(n))) == n);
  }
}
