package irvine.oeis.a278;

/**
 * A278064 Relative of Hofstadter Q-sequence: a(n) = n for 1 &lt;= n &lt;= 12; a(n) = a(n-a(n-1)) + a(n-a(n-2)) for n &gt; 12.
 * @author Georg Fischer, Gregory Morse
 */
public class A278064 extends A278063 {

  /** Construct the sequence. */
  public A278064() {
    super(12);
  }
}
