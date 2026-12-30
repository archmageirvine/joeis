package irvine.oeis.a331;

import irvine.oeis.Combiner;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a034.A034836;
import irvine.oeis.a038.A038548;

/**
 * A331078 a(n) = Sum_{k = 1..n} [u_2(k)*u_3(k)], where u_2 = A038548, u_3 = A034836.
 * @author Gregory Morse
 */
public class A331078 extends PartialSumSequence {

  /** Construct the sequence. */
  public A331078() {
    super(1, new Combiner(1, new A034836(), new A038548(), Combiner.MULTIPLY));
  }
}
