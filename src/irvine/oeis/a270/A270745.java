package irvine.oeis.a270;

/**
 * A270745 (r,1)-greedy sequence, where r(k) = k/phi^k and phi = golden ratio.
 * @author Gregory Morse
 */
public class A270745 extends A270744 {

  @Override
  protected long numerator(final long n) {
    return n;
  }
}
