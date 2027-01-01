package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006881;

/**
 * A354502 Squarefree semiprimes p*q such that (p*q+1+p-q)/2 and (p*q+1+q-p)/2 are prime.
 * @author Gregory Morse
 */
public class A354502 extends FilterSequence {

  /** Construct the sequence. */
  public A354502() {
    super(1, new A006881(), n -> {
      final Z d = Functions.GPF.z(n).subtract(Functions.LPF.z(n));
      return n.add(1).add(d).divide2().isProbablePrime() && n.add(1).subtract(d).divide2().isProbablePrime();
    });
  }
}
