package irvine.oeis.a220;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a125.A125134;

/**
 * A220136 Number of ways that a number n can be written as ddd...d where d is a digit in base b with 1 &lt; b &lt; n-1.
 * @author Gregory Morse
 */
public class A220136 extends LambdaSequence {

  /** Construct the sequence. */
  public A220136() {
    super(1, n -> Z.valueOf(A125134.representations(n)));
  }
}
