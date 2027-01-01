package irvine.oeis.a153;

import irvine.math.function.Functions;
import irvine.oeis.a001.A001006;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A153787 Largest proper divisor of Motzkin number A001006(n).
 * @author Gregory Morse
 */
public class A153787 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A153787() {
    super(2, new A001006().skip(2), n -> n.divide(Functions.LPF.z(n)));
  }
}
