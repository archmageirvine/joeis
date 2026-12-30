package irvine.oeis.a085;

import irvine.math.z.Z;

/**
 * A085596 Cycle lengths in a certain class of one-dimensional cellular automata.
 * @author Gregory Morse
 */
public class A085596 extends A085588 {

  @Override
  public Z next() {
    ++mN;
    // The pair (0, 1) and its image generate both time layers by
    // translation and superposition, so its period is the full order.
    Z previous = Z.ZERO;
    Z current = Z.ONE;
    long period = 0;
    do {
      final Z next = step(current).xor(previous);
      previous = current;
      current = next;
      ++period;
    } while (!previous.isZero() || !current.isOne());
    return Z.valueOf(period);
  }
}
