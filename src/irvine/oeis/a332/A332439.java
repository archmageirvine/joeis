package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a130.A130794;

/**
 * A332439 Primitive period of the partial sums of the periodic unsigned Schick sequence for N = 7 (A130794), taken modulo 14, and the related Euler tour using all regular 14-gon vertices.
 * @author Georg Fischer, Gregory Morse
 */
public class A332439 extends FiniteSequence {

  /** Construct the sequence. */
  public A332439() {
    super(0, FINITE, new Z[0]);
    final A130794 steps = new A130794();
    int v = 0;
    do {
      add(Z.valueOf(v));
      v = (v + steps.next().intValue()) % 14;
    } while (v != 0 || size() % 3 != 0);
  }
}
