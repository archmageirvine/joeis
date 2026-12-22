package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A130864 Numbers x such that x + reverse of x is a non-palindromic prime.
 * @author Gregory Morse
 */
public class A130864 extends FilterSequence {

  /** Construct the sequence. */
  public A130864() {
    super(0, new LambdaSequence(1, Z::valueOf), n ->
      n.add(Functions.REVERSE.z(10, n)).isProbablePrime() && !n.add(Functions.REVERSE.z(10,
        n)).equals(Functions.REVERSE.z(10, n.add(Functions.REVERSE.z(10, n)))));
  }
}
