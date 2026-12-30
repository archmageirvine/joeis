package irvine.oeis.a187;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a000.A000012;
import irvine.oeis.a057.A057617;

/**
 * A187595 Bernoulli-Kervaire-Milnor numbers.
 * @author Gregory Morse
 */
public class A187595 extends InterleaveSequence {

  /** Construct the sequence. */
  public A187595() {
    super(1, new A057617(), new A000012());
  }
}
