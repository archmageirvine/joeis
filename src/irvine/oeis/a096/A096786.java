package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A096786 Numbers n such that both n and n+1 are composite numbers that sum up to a Pythagorean prime (i.e., of the form 4k+1).
 * @author Gregory Morse
 */
public class A096786 extends FilterSequence {

  /** Construct the sequence. */
  public A096786() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(4)), n -> (!n.add(1).isProbablePrime()) && n.multiply(2).add(1).isProbablePrime());
  }
}
