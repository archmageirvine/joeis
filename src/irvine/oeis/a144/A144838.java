package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A144838 a(n) = Lucas(6^n).
 * @author Georg Fischer, Gregory Morse
 */
public class A144838 extends LambdaSequence {

  /** Construct the sequence. */
  public A144838() {
    super(1, n -> Functions.LUCAS.z(Z.valueOf(6).pow(n)));
  }
}
