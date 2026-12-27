package irvine.oeis.a109;

/**
 * A109212 In the decimal expansion of Pi, lengths of subsequences with sum = 100.
 * @author Gregory Morse
 */
public class A109212 extends A109210 {

  @Override
  protected long select(final long start, final int length) {
    return length;
  }
}
