package irvine.oeis.a296;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.UnitGroupLabels;

/**
 * A296080 Restricted growth sequence transform of A289625(1+phi(n)), where phi = A000010, Euler totient function.
 * @author Gregory Morse
 */
public class A296080 extends UnitGroupLabels {

  /** Construct the sequence. */
  public A296080() {
    super(1, new LambdaSequence(1, n -> Functions.PHI.z(n).add(1)), false);
  }
}
