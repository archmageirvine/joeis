package irvine.oeis.a289;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A289144 The difference between the second divisor of n and the penultimate divisor of n.
 * @author Gregory Morse
 */
public class A289144 extends LambdaSequence {

  /** Construct the sequence. */
  public A289144() {
    super(2, n -> {
      final Z p = Functions.LPF.z(n);
      return p.subtract(Z.valueOf(n).divide(p));
    });
  }
}
