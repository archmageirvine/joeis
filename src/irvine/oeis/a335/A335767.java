package irvine.oeis.a335;

/**
 * A335767 Numbers m such that m = S_af(m) = af(d_1)+af(d_2)+...+af(d_k) where d_1 d_2 ... d_n is the decimal expansion of m and af(m) = m!-(m-1)!+(m-2)!+...1! (alternating factorial) with S_af(0) = 1.
 * @author Georg Fischer, Gregory Morse
 */
public class A335767 extends A335961 {

  /** Construct the sequence. */
  public A335767() {
    super(1);
  }
}
