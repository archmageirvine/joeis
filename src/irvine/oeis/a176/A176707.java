package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A176707 Sum of digits of all distinct prime factors of n-th semiprime.
 * @author Gregory Morse
 */
public class A176707 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A176707() {
    super(1, new A001358(), n -> {
      final Z p = Functions.LPF.z(n);
      final Z q = n.divide(p);
      return p.equals(q) ? Functions.DIGIT_SUM.z(p) : Functions.DIGIT_SUM.z(p).add(Functions.DIGIT_SUM.z(q));
    });
  }
}
