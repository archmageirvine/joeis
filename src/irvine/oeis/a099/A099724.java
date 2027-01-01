package irvine.oeis.a099;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidRealSum;

/**
 * A099724 Decimal expansion of Sum_{k&gt;0} (A000040(k+1)-A000040(k))/exp(k), where A000040(k) gives the k-th prime number and exp(k) is the natural exponential of k.
 * @author Gregory Morse
 */
public class A099724 extends RapidRealSum {

  /** Construct the sequence. */
  public A099724() {
    super(0, 1, false,
      k -> CR.valueOf(-k).exp().multiply(Functions.PRIME.z(k + 1).subtract(Functions.PRIME.z(k))));
  }
}
