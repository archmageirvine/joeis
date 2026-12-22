package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A276049 Isolated deficient numbers that are prime.
 * @author Gregory Morse
 */
public class A276049 extends FilterSequence {

  /** Construct the sequence. */
  public A276049() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(3)), n ->
      n.isProbablePrime() && (Functions.SIGMA1.z(n.subtract(1)).compareTo(n.subtract(1)
        .multiply(2)) >= 0) && (Functions.SIGMA1.z(n.add(1)).compareTo(n.add(1).multiply(2)) >= 0));
  }
}
