package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a115.A115921;

/**
 * A113781 Numbers k such that the representation of phi(k) is a cyclic permutation of that of k, in base 10.
 * @author Gregory Morse
 */
public class A113781 extends FilterSequence {

  /** Construct the sequence. */
  public A113781() {
    super(1, new A115921(), n -> {
      final String s = n.toString();
      return (s + s).contains(Functions.PHI.z(n).toString());
    });
  }
}
