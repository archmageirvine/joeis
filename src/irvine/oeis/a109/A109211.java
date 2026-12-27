package irvine.oeis.a109;

/**
 * A109211 In the decimal expansion of Pi, positions of the final digit of subsequences with total sum = 100.
 * @author Gregory Morse
 */
public class A109211 extends A109210 {

  @Override
  protected long select(final long start, final int length) {
    return start + length - 1;
  }
}
