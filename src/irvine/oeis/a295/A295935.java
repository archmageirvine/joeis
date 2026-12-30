package irvine.oeis.a295;

import irvine.oeis.a089.A089723;
import irvine.oeis.transform.WeightedFactorizations;

/**
 * A295935 Number of twice-factorizations of n where the latter factorizations are constant, i.e., type (P,P,R).
 * @author Gregory Morse
 */
public class A295935 extends WeightedFactorizations {

  /** Construct the sequence. */
  public A295935() {
    super(1, new A089723(), Mode.UNRESTRICTED);
  }
}
