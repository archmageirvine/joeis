package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A144839 a(n) = Lucas(7^n).
 * @author Georg Fischer, Gregory Morse
 */
public class A144839 extends LambdaSequence {

  /** Construct the sequence. */
  public A144839() {
    super(1, n -> Functions.LUCAS.z(Z.valueOf(7).pow(n)));
  }
}
