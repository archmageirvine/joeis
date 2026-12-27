package irvine.oeis.a395;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a063.A063000;
import irvine.oeis.a063.A063001;
import irvine.oeis.a063.A063002;

/**
 * A395927 a(n) is the number of different possible words of length n that can be found in a Boggle grid.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A395927 extends FiniteSequence {

  /** Construct the sequence. */
  public A395927() {
    super(1, FINITE, new Z[0]);
    final A063000 corner = new A063000();
    final A063001 edge = new A063001();
    final A063002 interior = new A063002();
    add(Z.valueOf(16));
    Z t;
    while ((t = corner.next()) != null) {
      add(t.add(edge.next().multiply2()).add(interior.next()).multiply(4));
    }
  }
}
