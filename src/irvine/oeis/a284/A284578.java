package irvine.oeis.a284;

import java.util.Set;

import irvine.factor.factor.FermiDirac;
import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a260.A260443;

/**
 * A284578 a(n) = A059895(A260443(n), A260443(1+n)).
 * @author Gregory Morse
 */
public class A284578 extends Combiner {

  /** Construct the sequence. */
  public A284578() {
    super(0, new A260443(), new A260443().skip(), (x, y) -> {
      final Set<Z> s = FermiDirac.factors(x);
      final Set<Z> t = FermiDirac.factors(y);
      s.retainAll(t);
      return s.stream().reduce(Z.ONE, Z::multiply);
    });
  }
}
