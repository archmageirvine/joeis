package irvine.oeis.a353;

/**
 * A353846 Triangle read by rows where T(n,k) is the number of integer partitions of n with partition run-sum trajectory of length k.
 * @author Gregory Morse
 */
public class A353846 extends A353836 {

  private final boolean mLength;

  protected A353846(final boolean length) {
    mLength = length;
  }

  /** Construct the sequence. */
  public A353846() {
    this(true);
  }

  @Override
  protected int statistic(final int[] p) {
    int[] parts = p;
    int length = p.length == 0 ? 0 : 1;
    while (true) {
      final int[] next = runSums(parts);
      if (next.length == parts.length) {
        return mLength ? length : parts.length;
      }
      ++length;
      parts = next;
    }
  }
}
