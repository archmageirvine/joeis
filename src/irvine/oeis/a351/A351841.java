package irvine.oeis.a351;

/**
 * A351841 Lexicographically earliest infinite sequence of distinct positive integers such that a(1) = 1 and a(n) + a(n+1) is divisible by the last digit of a(n+1). No term ending in zero is allowed in the sequence.
 * @author Gregory Morse
 */
public class A351841 extends A351840 {

  /** Construct the sequence. */
  public A351841() {
    super(true);
  }
}
