package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A336263 Numbers of the form k + s + 2*k*s where k is a positive integer and s is a Sundaram number (A159919).
 * @author Gregory Morse
 */
public class A336263 extends FilterSequence {

  /** Construct the sequence. */
  public A336263() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.BIG_OMEGA.z(n.multiply(2).add(1)).compareTo(Z.valueOf(3)) >= 0);
  }
}
