package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.oeis.a002.A002808;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A155487 Difference between n-th composite number and twice its least prime factor.
 * @author Gregory Morse
 */
public class A155487 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A155487() {
    super(1, new A002808(), k -> k.subtract(Functions.LPF.z(k).multiply2()));
  }
}
